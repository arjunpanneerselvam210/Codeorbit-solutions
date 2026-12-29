# [4154. Permutation Difference Between Two Strings II](https://leetcode.com/problems/permutation-difference-between-two-strings-ii/)

## Medium

---

<p>You are given two strings <code>s</code> and <code>t</code> of the <strong>same</strong> length, consisting of lowercase English letters, where <code>t</code> is an <strong><span>anagram</span></strong> of <code>s</code>.</p>

<p>A pairing is <strong>valid</strong> if every index <code>i</code> of <code>s</code> is paired with <strong>exactly one</strong> index <code>j</code> of <code>t</code> such that <code>s[i] == t[j]</code>, and every index of <code>t</code> is used <strong>exactly once</strong>.</p>

<p>The <strong>permutation difference</strong> of a pairing is the sum of <code>|i - j|</code> over all pairs <code>(i, j)</code>, where <code>|i - j|</code> denotes the <strong>absolute</strong> difference between <code>i</code> and <code>j</code>.</p>

<p>Return the <strong>minimum</strong> possible <strong>permutation difference</strong> among all valid pairings.</p>

<p>&nbsp;</p>
<p><strong>Example 1:</strong></p>


<p><strong>Input:</strong> <span>s = "abc", t = "bac"</span></p>

<p><strong>Output:</strong> <span>2</span></p>

<p><strong>Explanation:</strong></p>

<p>Every character occurs exactly once, so only one pairing is possible:</p>

<table>
	<thead>
		<tr>
			<th>Character</th>
			<th>Indices in s</th>
			<th>Indices in t</th>
			<th>Pairs Chosen</th>
			<th>Cost</th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td>'a'</td>
			<td>0</td>
			<td>1</td>
			<td>(0, 1)</td>
			<td>|0 - 1| = 1</td>
		</tr>
		<tr>
			<td>'b'</td>
			<td>1</td>
			<td>0</td>
			<td>(1, 0)</td>
			<td>|1 - 0| = 1</td>
		</tr>
		<tr>
			<td>'c'</td>
			<td>2</td>
			<td>2</td>
			<td>(2, 2)</td>
			<td>|2 - 2| = 0</td>
		</tr>
	</tbody>
</table>

<p>The permutation difference is <code>1 + 1 + 0 = 2</code>.</p>


<p><strong>Example 2:</strong></p>


<p><strong>Input:</strong> <span>s = "aab", t = "aba"</span></p>

<p><strong>Output:</strong> <span>2</span></p>

<p><strong>Explanation:</strong></p>

<p>The character <code>'a'</code> occurs twice, so its two occurrences can be paired in two ways. The optimal one is shown below:</p>

<table>
	<thead>
		<tr>
			<th>Character</th>
			<th>Indices in s</th>
			<th>Indices in t</th>
			<th>Pairs Chosen</th>
			<th>Cost</th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td>'a'</td>
			<td>0, 1</td>
			<td>0, 2</td>
			<td>(0, 0), (1, 2)</td>
			<td>|0 - 0| + |1 - 2| = 1</td>
		</tr>
		<tr>
			<td>'b'</td>
			<td>2</td>
			<td>1</td>
			<td>(2, 1)</td>
			<td>|2 - 1| = 1</td>
		</tr>
	</tbody>
</table>

<p>The minimum permutation difference is <code>1 + 1 = 2</code>.</p>


<p><strong>Example 3:</strong></p>


<p><strong>Input:</strong> <span>s = "abba", t = "baab"</span></p>

<p><strong>Output:</strong> <span>4</span></p>

<p><strong>Explanation:</strong></p>

<p>Both characters occur twice, so each can be paired in two ways. The optimal one is shown below:</p>

<table>
	<thead>
		<tr>
			<th>Character</th>
			<th>Indices in s</th>
			<th>Indices in t</th>
			<th>Pairs Chosen</th>
			<th>Cost</th>
		</tr>
	</thead>
	<tbody>
		<tr>
			<td>'a'</td>
			<td>0, 3</td>
			<td>1, 2</td>
			<td>(0, 1), (3, 2)</td>
			<td>|0 - 1| + |3 - 2| = 2</td>
		</tr>
		<tr>
			<td>'b'</td>
			<td>1, 2</td>
			<td>0, 3</td>
			<td>(1, 0), (2, 3)</td>
			<td>|1 - 0| + |2 - 3| = 2</td>
		</tr>
	</tbody>
</table>

<p>The minimum permutation difference is <code>2 + 2 = 4</code>.</p>


<p>&nbsp;</p>
<p><strong>Constraints:</strong></p>

<ul>
	<li><code>1 &lt;= s.length == t.length &lt;= 5 * 10<sup>5</sup></code></li>
	<li><code>s</code> and <code>t</code> consist of lowercase English letters.</li>
	<li><code>t</code> is an anagram of <code>s</code>.</li>
</ul>

<!-- codeorbit-submission-151 -->
