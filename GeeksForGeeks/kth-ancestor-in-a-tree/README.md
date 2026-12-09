# [Kth Ancestor in a Tree](https://www.geeksforgeeks.org/problems/kth-ancestor-in-a-tree/1)

## Medium

---

<p><span>Given a <strong>binary tree </strong>with <strong>n</strong> nodes, a target <strong>node</strong> value, and a positive integer <strong>k</strong>, find the <strong>kth ancestor</strong> of the given node.</span></p>
<p><span>The kth ancestor of a node is the node that lies k levels above it in the tree. If the given node does not have a kth ancestor, return <strong>-1</strong>.</span></p>
<p><strong><span>Notes</span></strong></p>
<ul>
<li><span>It is guaranteed that the given node exists in the binary tree.</span></li>
<li><span>All node values in the tree are <strong>distinct</strong>.</span></li>
</ul>
<p><span><strong>Examples :</strong></span></p>
<pre><span><strong>Input: </strong>root = [1, 2, 3, 4, 5], k = 2, node = 4<br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/700682/Web/Other/blobid0_1745302099.jpg"><br></span><span><strong>Output:</strong> 1
<strong>Explanation: </strong>The ancestors of node 4 are 2 and 1. Moving 2 levels upward from node 4 reaches node 1, so the output is 1.</span></pre>
<pre><span><strong>Input: </strong>root = [1, 2, 3], k = 1, n</span><span>ode = 3 &nbsp;  <br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/927974/Web/Other/blobid1_1778226172.png"><br></span><span><strong>Output: </strong>1
<strong>Explanation: </strong>The parent (1st ancestor) of node 3 is 1. Therefore, the output is 1.<br></span></pre>
<pre><span><strong>Input: </strong>root = [1, 3, 2], k = 3, n</span><span><span>ode = 2  <br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/927974/Web/Other/blobid6_1778225798.png"><br></span><strong>Output:</strong><span> -1<br></span><strong>Explanation: </strong><span>Node 2 has only one ancestor, which is 1. Since a 3rd ancestor does not exist, the output is -1.</span></span></pre>
<p><span><strong>Constraints:</strong><br>1 ≤ n&nbsp;</span><span>≤ </span><span>10</span><sup>5<br></sup><span>1 ≤&nbsp;k ≤&nbsp;100<br>1 ≤ Node-&gt;data ≤&nbsp;n</span></p>

<!-- codeorbit-submission-35 -->

## Java — 2026-12-09T08:37:43.856Z

HashMap
