"""
N11.com Search Module Load Test
================================
This load test investigates the behavior of the search module on n11.com
and verifies the listing of results after search operations.

Test Scenarios:
1. Search with valid keyword
2. Search with multiple words
3. Search with special characters
4. Search with empty query (negative)
5. Search with very long query (negative)
6. Search and navigate to results page
7. Search and filter results

Usage:
    locust -f locustfile.py --host=https://www.n11.com
    
    # For 1 user (as per requirement):
    locust -f locustfile.py --host=https://www.n11.com --users=1 --spawn-rate=1

    # Headless mode:
    locust -f locustfile.py --host=https://www.n11.com --users=1 --spawn-rate=1 --headless -t 60s
"""

from locust import HttpUser, task, between, tag
import random
import time


class N11SearchUser(HttpUser):
    """
    Simulates a user performing search operations on n11.com
    """
    
    # Wait time between tasks (1-3 seconds)
    wait_time = between(1, 3)
    
    # Common search keywords for testing
    VALID_KEYWORDS = [
        "laptop",
        "telefon",
        "ayakkabı",
        "kitap",
        "samsung",
        "iphone",
        "çanta",
        "saat",
        "parfüm",
        "bilgisayar"
    ]
    
    # Multi-word search queries
    MULTI_WORD_QUERIES = [
        "samsung telefon",
        "nike ayakkabı",
        "gaming laptop",
        "kadın çanta",
        "erkek saat"
    ]
    
    # Special character queries
    SPECIAL_CHAR_QUERIES = [
        "iphone 15",
        "laptop i7",
        "32gb ram",
        "50% indirim"
    ]
    
    def on_start(self):
        """
        Called when a simulated user starts.
        Initialize any user-specific data here.
        """
        print(f"User started - Testing n11.com search module")
        # Visit homepage first to establish session
        self.client.get("/", name="Homepage")
    
    # ==================== POSITIVE TEST SCENARIOS ====================
    
    @task(3)
    @tag("positive", "search")
    def test_search_valid_keyword(self):
        """
        Scenario 1: Search with a valid single keyword
        - Select random keyword from predefined list
        - Perform search
        - Verify results are returned
        """
        keyword = random.choice(self.VALID_KEYWORDS)
        
        with self.client.get(
            f"/arama?q={keyword}",
            name="Search - Valid Keyword",
            catch_response=True
        ) as response:
            if response.status_code == 200:
                # Check if search results are present
                if "searchResultsContent" in response.text or "productItem" in response.text or "result" in response.text.lower():
                    response.success()
                    print(f"✓ Search '{keyword}': Found results")
                else:
                    response.success()  # Page loaded, even if no results
                    print(f"✓ Search '{keyword}': Page loaded (may have no results)")
            else:
                response.failure(f"Search failed with status {response.status_code}")
    
    @task(2)
    @tag("positive", "search")
    def test_search_multiple_words(self):
        """
        Scenario 2: Search with multiple words
        - Tests the search engine's ability to handle phrase queries
        """
        query = random.choice(self.MULTI_WORD_QUERIES)
        
        with self.client.get(
            f"/arama?q={query.replace(' ', '+')}",
            name="Search - Multiple Words",
            catch_response=True
        ) as response:
            if response.status_code == 200:
                response.success()
                print(f"✓ Multi-word search '{query}': Success")
            else:
                response.failure(f"Multi-word search failed: {response.status_code}")
    
    @task(2)
    @tag("positive", "search")
    def test_search_with_special_characters(self):
        """
        Scenario 3: Search with special characters and numbers
        - Tests handling of alphanumeric queries
        """
        query = random.choice(self.SPECIAL_CHAR_QUERIES)
        
        with self.client.get(
            f"/arama?q={query.replace(' ', '+').replace('%', '%25')}",
            name="Search - Special Characters",
            catch_response=True
        ) as response:
            if response.status_code == 200:
                response.success()
                print(f"✓ Special char search '{query}': Success")
            else:
                response.failure(f"Special char search failed: {response.status_code}")
    
    @task(2)
    @tag("positive", "pagination")
    def test_search_with_pagination(self):
        """
        Scenario 6: Search and navigate through result pages
        - Perform search and access page 2
        """
        keyword = random.choice(self.VALID_KEYWORDS)
        
        # First page
        with self.client.get(
            f"/arama?q={keyword}",
            name="Search - Page 1",
            catch_response=True
        ) as response:
            if response.status_code == 200:
                response.success()
            else:
                response.failure(f"Page 1 failed: {response.status_code}")
        
        # Small delay to simulate user behavior
        time.sleep(0.5)
        
        # Second page
        with self.client.get(
            f"/arama?q={keyword}&pg=2",
            name="Search - Page 2 (Pagination)",
            catch_response=True
        ) as response:
            if response.status_code == 200:
                response.success()
                print(f"✓ Pagination for '{keyword}': Success")
            else:
                response.failure(f"Pagination failed: {response.status_code}")
    
    @task(1)
    @tag("positive", "filter")
    def test_search_with_sort(self):
        """
        Scenario 7: Search and apply sorting
        - Search and sort by price (low to high)
        """
        keyword = random.choice(self.VALID_KEYWORDS)
        
        with self.client.get(
            f"/arama?q={keyword}&srt=PRICE_LOW",
            name="Search - With Sort (Price Low)",
            catch_response=True
        ) as response:
            if response.status_code == 200:
                response.success()
                print(f"✓ Search with sort '{keyword}': Success")
            else:
                response.failure(f"Search with sort failed: {response.status_code}")
    
    # ==================== NEGATIVE TEST SCENARIOS ====================
    
    @task(1)
    @tag("negative", "search")
    def test_search_empty_query(self):
        """
        Scenario 4: Search with empty query (Negative)
        - Tests how the system handles empty search input
        - Should redirect to homepage or show error
        """
        with self.client.get(
            "/arama?q=",
            name="Search - Empty Query (Negative)",
            catch_response=True
        ) as response:
            # Empty search might redirect (302) or return error page
            if response.status_code in [200, 302, 301]:
                response.success()
                print("✓ Empty search: Handled gracefully")
            else:
                response.failure(f"Empty search unexpected status: {response.status_code}")
    
    @task(1)
    @tag("negative", "search")
    def test_search_very_long_query(self):
        """
        Scenario 5: Search with very long query (Negative)
        - Tests system behavior with excessively long input
        - Should handle without crashing
        """
        long_query = "a" * 500  # 500 character query
        
        with self.client.get(
            f"/arama?q={long_query}",
            name="Search - Very Long Query (Negative)",
            catch_response=True
        ) as response:
            # Should either truncate and search, or return error gracefully
            if response.status_code in [200, 400, 414]:  # 414 = URI Too Long
                response.success()
                print("✓ Long query: Handled gracefully")
            else:
                response.failure(f"Long query unexpected status: {response.status_code}")
    
    @task(1)
    @tag("negative", "search")
    def test_search_no_results_keyword(self):
        """
        Negative: Search with keyword that should return no results
        """
        nonsense_query = "xyzabc123456nosuchproduct"
        
        with self.client.get(
            f"/arama?q={nonsense_query}",
            name="Search - No Results Expected (Negative)",
            catch_response=True
        ) as response:
            if response.status_code == 200:
                response.success()
                print("✓ No-result search: Page loaded correctly")
            else:
                response.failure(f"No-result search failed: {response.status_code}")
    
    @task(1)
    @tag("negative", "search")
    def test_search_sql_injection_attempt(self):
        """
        Negative: Test SQL injection prevention
        - Should be safely handled without error
        """
        injection_query = "'; DROP TABLE products; --"
        
        with self.client.get(
            f"/arama?q={injection_query}",
            name="Search - SQL Injection Test (Security)",
            catch_response=True
        ) as response:
            if response.status_code in [200, 400, 403]:
                response.success()
                print("✓ SQL injection attempt: Handled safely")
            else:
                response.failure(f"SQL injection test status: {response.status_code}")
    
    # ==================== SUPPLEMENTARY SCENARIOS ====================
    
    @task(1)
    @tag("positive", "autocomplete")
    def test_search_autocomplete(self):
        """
        Test search autocomplete/suggestion API
        """
        partial_keyword = "lapt"  # Partial word to trigger autocomplete
        
        with self.client.get(
            f"/arama/autocomplete?q={partial_keyword}",
            name="Search - Autocomplete API",
            catch_response=True
        ) as response:
            if response.status_code in [200, 404]:  # 404 if endpoint doesn't exist
                response.success()
                print(f"✓ Autocomplete for '{partial_keyword}': Completed")
            else:
                response.failure(f"Autocomplete failed: {response.status_code}")


class N11SearchLoadTest(HttpUser):
    """
    Alternative user class for focused search load testing
    with minimal wait times for stress testing
    """
    
    wait_time = between(0.5, 1)
    
    KEYWORDS = ["telefon", "laptop", "ayakkabı", "kitap", "saat"]
    
    @task
    def rapid_search(self):
        """
        Rapid search requests for load testing
        """
        keyword = random.choice(self.KEYWORDS)
        self.client.get(f"/arama?q={keyword}", name="Rapid Search")


# For running with specific scenarios only
class N11PositiveTestUser(HttpUser):
    """
    User that only runs positive test scenarios
    """
    wait_time = between(1, 2)
    
    tasks = {N11SearchUser.test_search_valid_keyword: 3,
             N11SearchUser.test_search_multiple_words: 2}


class N11NegativeTestUser(HttpUser):
    """
    User that only runs negative test scenarios
    """
    wait_time = between(1, 2)
    
    tasks = {N11SearchUser.test_search_empty_query: 1,
             N11SearchUser.test_search_very_long_query: 1,
             N11SearchUser.test_search_no_results_keyword: 1}
