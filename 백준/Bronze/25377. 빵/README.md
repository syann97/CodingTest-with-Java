# [Bronze IV] 빵 - 25377 

[문제 링크](https://acmicpc.net/problem/25377) 

### 성능 요약

메모리: 13400 KB, 시간: 81 ms, 언어: Java 8, 점수: 100점

### 분류

구현

### 제출 일자

2026년 12월 26일 00:52:03

### 문제 설명

<p>KOI 빵은 프로그래밍을 공부하는 학생들에게 인기를 끌고 있다. 이 빵은 맛있을 뿐 아니라, 안에 프로그래밍에 큰 도움이 되는 여러 가지 힌트가 담겨 있어서 매우 인기가 높다.</p>

<p>이렇게 인기가 높기 때문에, 사람들은 KOI 빵이 가게에 들어오자마자 바로 모두 사 간다. KOI 빵을 사려면 빵이 오기 전에 가게에 가서 기다리고 있거나, 빵이 오는 순간에 정확히 맞추어 와야 한다.</p>

<p>N개의 가게가 있고, 현재 위치에서 이 가게까지 가는 데 걸리는 시간, 그리고 KOI 빵이 이 가게에 들어올 때까지 남은 시간이 각각 주어진다. 빵이 가게에 도착하는 순간이나 도착하기 전에 가게에 갈 수 있으면 KOI 빵을 살 수 있고, 빵이 도착한 이후에 가게에 가면 이미 늦어서 빵이 없다.</p>

<p>가장 빨리 몇 분 뒤에 KOI 빵을 구할 수 있는지 구하는 프로그램을 작성하시오. KOI 빵을 구할 수 있는 방법이 없을 수도 있다.</p>

### 입력 

 <p>첫 번째 줄에 가게의 수 N이 주어진다.</p>

<p>두 번째 줄부터 N개의 줄에 걸쳐, 한 줄에 하나씩 현재 위치에서 가게까지 가는 데 걸리는 시간 A와, 현재 시점에서 빵이 들어올 때까지 시간 B가 공백을 사이에 두고 주어진다.</p>

### 출력 

 <p>KOI 빵을 살 수 없다면, -1을 출력한다.</p>

<p>KOI 빵을 살 수 있다면, 현재 시점에서 빵을 구하는 데 걸리는 최소 시간을 출력한다.</p>

### 서브태스크

<div class="table-responsive"><table class="table table-bordered td-middle subtask-table" style="width: 100%;"><thead><tr><th style="width: 5%;">번호</th><th style="width: 5%;">배점</th><th style="width: 90%;">제한</th></tr></thead><tbody><tr data-subtask-id="1"><td>1</td><td>19</td><td class="subtask-body"><p>N = 1.</p>
</td></tr><tr data-subtask-id="2"><td>2</td><td>18</td><td class="subtask-body"><p>모든 가게에 대해 A = 0.</p>
</td></tr><tr data-subtask-id="3"><td>3</td><td>17</td><td class="subtask-body"><p>모든 가게에 대해 B = 10.</p>
</td></tr><tr data-subtask-id="4"><td>4</td><td>16</td><td class="subtask-body"><p>모든 가게에 대해 A &gt; B.</p>
</td></tr><tr data-subtask-id="5"><td>5</td><td>15</td><td class="subtask-body"><p>모든 가게에 대해 A ≤ B.</p>
</td></tr><tr data-subtask-id="6"><td>6</td><td>15</td><td class="subtask-body"><p>추가 제약 조건 없음.</p>
</td></tr></tbody></table></div>

