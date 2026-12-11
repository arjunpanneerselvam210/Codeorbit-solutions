# [Run Length Encoding](https://www.geeksforgeeks.org/problems/run-length-encoding/1)

## Easy

---

<p><span>Given a string <strong>s</strong>, implement a function encode that performs run-length encoding on the string.&nbsp;</span><span>Run-length encoding is a form of compression where consecutive occurrences of the same character are replaced by the character followed by the count of its occurrences.</span></p><p><span><strong>Examples:</strong></span></p><pre><span><strong>Input: </strong>s = aaaabbbccc
<strong>Output: </strong>a4b3c3<strong>
Explanation: </strong>The character 'a' repeated 4 times consecutively and 'b' 3 times, 'c' also 3 times, so answer for this test case is a4b3c3.
</span></pre><pre><span><strong>Input: </strong>s = abbbcdddd
<strong>Output: </strong>a1b3c1d4<br><strong>Explanation:  </strong></span><span>The character 'a' is</span><span><span> repeated 1 time, 'b' 3 times, 'c' 1 time and 'd' repeated 4 times, so answer for this test case is a1b3c1d4.</span></span></pre><pre><span><strong>Input: </strong>s = g
<strong>Output: </strong>g1</span></pre><p><strong>Constraints:</strong> 1 ≤ s.size() ≤ 10^6 s consists only of lowercase English alphabets</p>

<!-- codeorbit-submission-73 -->
