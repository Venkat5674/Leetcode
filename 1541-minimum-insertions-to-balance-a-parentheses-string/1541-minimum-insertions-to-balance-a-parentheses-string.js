
var minInsertions = function(s) {
    let count = 0;
    let insertions = 0;

    for (let i = 0; i < s.length; i++) {
        if (s[i] === '(') {
            count++;
        } else {
            // Ensure every '(' is followed by two ')'
            if (i + 1 < s.length && s[i + 1] === ')') {
                i++;
            } else {
                insertions++;
            }

            // Match the closing brackets with an opening bracket
            if (count > 0) {
                count--;
            } else {
                insertions++;
            }
        }
    }

    return insertions + count * 2;
};
