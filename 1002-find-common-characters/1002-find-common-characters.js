/**
 * @param {string[]} words
 * @return {string[]}
 */
var commonChars = function(words) {
    const main_map = new Map();

    for (let i = 0; i < words.length; i++) {

        const freq_map = new Map();

        // Count characters
        for (let j = 0; j < words[i].length; j++) {
            const ch = words[i].charAt(j);

            freq_map.set(ch, (freq_map.get(ch) || 0) + 1);
        }

        // First word
        if (i === 0) {
            for (const [ch, count] of freq_map) {
                main_map.set(ch, count);
            }
        }

        // Compare with previous common characters
        else {
            for (const [ch, count] of main_map) {

                if (freq_map.has(ch)) {
                    main_map.set(
                        ch,
                        Math.min(count, freq_map.get(ch))
                    );
                } else {
                    main_map.delete(ch);
                }
            }
        }
    }

    // Create result
    const result = [];

    for (const [ch, count] of main_map) {
        for (let i = 0; i < count; i++) {
            result.push(ch);
        }
    }

    return result;
};