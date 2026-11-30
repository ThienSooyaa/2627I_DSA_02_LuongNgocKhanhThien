# DFS algorithm in Python


# DFS algorithm
def dfs(graph, start, visited=None):
    if visited is None:
        visited = set()
    visited.add(start)
    print(start, end=' -> ')

    # Dùng sorted() nếu muốn duyệt đúng thứ tự bảng chữ cái như trên bảng
    for nxt in sorted(graph[start]):
        if nxt not in visited:
            dfs(graph, nxt, visited)
    return visited

graph = {
    'A': {'B', 'G'},
    'B': {'A', 'C', 'G'},
    'C': {'B', 'E'},
    'D': {'J', 'K'},
    'E': {'C', 'J', 'K'},
    'F': {'J', 'K'},
    'G': {'A', 'B', 'J'},
    'J': {'D', 'E', 'F', 'G'},
    'K': {'D', 'E', 'F'}
}

dfs(graph, 'A')