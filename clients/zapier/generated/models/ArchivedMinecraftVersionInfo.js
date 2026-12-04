const utils = require('../utils/utils');
const AnyType = require('../models/AnyType');
const AssetIndex = require('../models/AssetIndex');
const Library = require('../models/Library');

module.exports = {
    fields: (prefix = '', isInput = true, isArrayChild = false) => {
        const {keyPrefix, labelPrefix} = utils.buildKeyAndLabel(prefix, isInput, isArrayChild)
        return [
            {
                key: `${keyPrefix}id`,
                label: `[${labelPrefix}id]`,
                type: 'string',
            },
            {
                key: `${keyPrefix}type`,
                label: `[${labelPrefix}type]`,
                type: 'string',
            },
            {
                key: `${keyPrefix}time`,
                label: `Version timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string. - [${labelPrefix}time]`,
                type: 'string',
            },
            {
                key: `${keyPrefix}releaseTime`,
                label: `Release timestamp. Archived files commonly use a plain date (e.g. `2011-10-06`) rather than a full RFC 3339 date-time, so this is modelled as a string. - [${labelPrefix}releaseTime]`,
                type: 'string',
            },
            {
                key: `${keyPrefix}assets`,
                label: `[${labelPrefix}assets]`,
                type: 'string',
            },
            ...AssetIndex.fields(`${keyPrefix}assetIndex`, isInput),
            {
                key: `${keyPrefix}mainClass`,
                label: `[${labelPrefix}mainClass]`,
                type: 'string',
            },
            {
                key: `${keyPrefix}minecraftArguments`,
                label: `Legacy launcher argument template used by older version JSON files. - [${labelPrefix}minecraftArguments]`,
                type: 'string',
            },
            {
                key: `${keyPrefix}minimumLauncherVersion`,
                label: `[${labelPrefix}minimumLauncherVersion]`,
                type: 'integer',
            },
            {
                key: `${keyPrefix}libraries`,
                label: `[${labelPrefix}libraries]`,
                children: Library.fields(`${keyPrefix}libraries${!isInput ? '[]' : ''}`, isInput, true), 
            },
        ]
    },
    mapping: (bundle, prefix = '') => {
        const {keyPrefix} = utils.buildKeyAndLabel(prefix)
        return {
            'id': bundle.inputData?.[`${keyPrefix}id`],
            'type': bundle.inputData?.[`${keyPrefix}type`],
            'time': bundle.inputData?.[`${keyPrefix}time`],
            'releaseTime': bundle.inputData?.[`${keyPrefix}releaseTime`],
            'assets': bundle.inputData?.[`${keyPrefix}assets`],
            'assetIndex': utils.removeIfEmpty(AssetIndex.mapping(bundle, `${keyPrefix}assetIndex`)),
            'mainClass': bundle.inputData?.[`${keyPrefix}mainClass`],
            'minecraftArguments': bundle.inputData?.[`${keyPrefix}minecraftArguments`],
            'minimumLauncherVersion': bundle.inputData?.[`${keyPrefix}minimumLauncherVersion`],
            'libraries': utils.childMapping(bundle.inputData?.[`${keyPrefix}libraries`], `${keyPrefix}libraries`, Library),
        }
    },
}
