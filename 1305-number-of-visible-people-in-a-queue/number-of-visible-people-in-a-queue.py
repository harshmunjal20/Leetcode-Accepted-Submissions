class Solution:
    def canSeePersonsCount(self, heights: list[int]) -> list[int]:
        heightsLen = len(heights)
        stack = []
        ans = [0] * heightsLen
        stack.append(heightsLen - 1)

        for idx in range(heightsLen - 2, -1, -1):
            count = 0

            while stack and heights[stack[-1]] < heights[idx]:
                count += 1
                stack.pop()

            if stack:
                ans[idx] = count + 1
            else:
                ans[idx] = count

            stack.append(idx)

        return ans
            
