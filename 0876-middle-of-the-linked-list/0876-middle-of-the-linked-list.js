/**
 * Definition for singly-linked list.
 * function ListNode(val, next) {
 *     this.val = (val===undefined ? 0 : val)
 *     this.next = (next===undefined ? null : next)
 * }
 */
/**
 * @param {ListNode} head
 * @return {ListNode}
 */
var middleNode = function(head) {

        let count = 0;

        let temp = head;

        // First traversal: count nodes
        while (temp != null) {
            count++;
            temp = temp.next;
        }

        // Find middle index
        let mid = Math.floor(count / 2);

        temp = head;

        // Second traversal: reach middle
        for (let i = 0; i < mid; i++) {
            temp = temp.next;
        }

        return temp;

};