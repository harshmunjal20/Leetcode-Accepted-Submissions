class Solution:
    def canSeePersonsCount(self, heights: list[int]) -> list[int]:
        totalHeights = len(heights)
        stack = []
        ans = [0] * totalHeights

        for idx in range(totalHeights - 1, -1, -1):
            while stack and heights[stack[-1]] < heights[idx]:
                ans[idx] += 1
                stack.pop()

            if stack:
                ans[idx] += 1
            
            stack.append(idx)

        return ans