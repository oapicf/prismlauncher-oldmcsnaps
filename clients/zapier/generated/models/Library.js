const utils = require('../utils/utils');
const AnyType = require('../models/AnyType');

module.exports = {
    fields: (prefix = '', isInput = true, isArrayChild = false) => {
        const {keyPrefix, labelPrefix} = utils.buildKeyAndLabel(prefix, isInput, isArrayChild)
        return [
            {
                key: `${keyPrefix}name`,
                label: `Maven-style coordinate of the library. - [${labelPrefix}name]`,
                type: 'string',
            },
            {
                key: `${keyPrefix}downloads`,
                label: `[${labelPrefix}downloads]`,
                dict: true,
            },
            {
                key: `${keyPrefix}natives`,
                label: `[${labelPrefix}natives]`,
                dict: true,
            },
            {
                key: `${keyPrefix}extract`,
                label: `[${labelPrefix}extract]`,
                dict: true,
            },
            {
                key: `${keyPrefix}rules`,
                label: `[${labelPrefix}rules]`,
                list: true,
                type: 'object',
            },
        ]
    },
    mapping: (bundle, prefix = '') => {
        const {keyPrefix} = utils.buildKeyAndLabel(prefix)
        return {
            'name': bundle.inputData?.[`${keyPrefix}name`],
            'downloads': bundle.inputData?.[`${keyPrefix}downloads`],
            'natives': bundle.inputData?.[`${keyPrefix}natives`],
            'extract': bundle.inputData?.[`${keyPrefix}extract`],
            'rules': bundle.inputData?.[`${keyPrefix}rules`],
        }
    },
}
