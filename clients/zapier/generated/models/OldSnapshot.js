const utils = require('../utils/utils');

module.exports = {
    fields: (prefix = '', isInput = true, isArrayChild = false) => {
        const {keyPrefix, labelPrefix} = utils.buildKeyAndLabel(prefix, isInput, isArrayChild)
        return [
            {
                key: `${keyPrefix}id`,
                label: `PrismLauncher's identifier for the Minecraft version. - [${labelPrefix}id]`,
                required: true,
                type: 'string',
            },
            {
                key: `${keyPrefix}wiki`,
                label: `Minecraft Wiki page for the version. - [${labelPrefix}wiki]`,
                required: true,
                type: 'string',
            },
            {
                key: `${keyPrefix}url`,
                label: `URL of the archived Minecraft version JSON. Use this value as the authoritative location of the version metadata; do not assume its filename can always be derived from `id`. - [${labelPrefix}url]`,
                required: true,
                type: 'string',
            },
            {
                key: `${keyPrefix}sha1`,
                label: `SHA-1 digest of the archived client JAR. - [${labelPrefix}sha1]`,
                required: true,
                type: 'string',
            },
            {
                key: `${keyPrefix}size`,
                label: `Size of the archived client JAR in bytes. - [${labelPrefix}size]`,
                required: true,
                type: 'number',
            },
            {
                key: `${keyPrefix}jar`,
                label: `Direct URL of the archived Minecraft client JAR. - [${labelPrefix}jar]`,
                required: true,
                type: 'string',
            },
        ]
    },
    mapping: (bundle, prefix = '') => {
        const {keyPrefix} = utils.buildKeyAndLabel(prefix)
        return {
            'id': bundle.inputData?.[`${keyPrefix}id`],
            'wiki': bundle.inputData?.[`${keyPrefix}wiki`],
            'url': bundle.inputData?.[`${keyPrefix}url`],
            'sha1': bundle.inputData?.[`${keyPrefix}sha1`],
            'size': bundle.inputData?.[`${keyPrefix}size`],
            'jar': bundle.inputData?.[`${keyPrefix}jar`],
        }
    },
}
