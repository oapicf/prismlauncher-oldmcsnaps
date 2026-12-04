const utils = require('../utils/utils');
const OldSnapshot = require('../models/OldSnapshot');

module.exports = {
    fields: (prefix = '', isInput = true, isArrayChild = false) => {
        const {keyPrefix, labelPrefix} = utils.buildKeyAndLabel(prefix, isInput, isArrayChild)
        return [
            {
                key: `${keyPrefix}old_snapshots`,
                label: `[${labelPrefix}old_snapshots]`,
                children: OldSnapshot.fields(`${keyPrefix}old_snapshots${!isInput ? '[]' : ''}`, isInput, true), 
            },
        ]
    },
    mapping: (bundle, prefix = '') => {
        const {keyPrefix} = utils.buildKeyAndLabel(prefix)
        return {
            'old_snapshots': utils.childMapping(bundle.inputData?.[`${keyPrefix}old_snapshots`], `${keyPrefix}old_snapshots`, OldSnapshot),
        }
    },
}
