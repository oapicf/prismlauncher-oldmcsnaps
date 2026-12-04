<?php
declare(strict_types=1);

namespace App\DTO;

use Articus\DataTransfer\Annotation as DTA;

/**
 * Minecraft launcher/version metadata archived by Internet Archive. Historical files vary by version, so this schema models the commonly useful launcher fields while allowing additional legacy fields.
 */
class ArchivedMinecraftVersionInfo
{
    /**
     * @DTA\Data(field="id", nullable=true)
     * @DTA\Validator(name="Scalar", options={"type":"string"})
     */
    public ?string $id = null;

    /**
     * @DTA\Data(field="type", nullable=true)
     * @DTA\Validator(name="Scalar", options={"type":"string"})
     */
    public ?string $type = null;

    /**
     * Version timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.
     * @DTA\Data(field="time", nullable=true)
     * @DTA\Validator(name="Scalar", options={"type":"string"})
     */
    public ?string $time = null;

    /**
     * Release timestamp. Archived files commonly use a plain date (e.g. &#x60;2011-10-06&#x60;) rather than a full RFC 3339 date-time, so this is modelled as a string.
     * @DTA\Data(field="releaseTime", nullable=true)
     * @DTA\Validator(name="Scalar", options={"type":"string"})
     */
    public ?string $release_time = null;

    /**
     * @DTA\Data(field="assets", nullable=true)
     * @DTA\Validator(name="Scalar", options={"type":"string"})
     */
    public ?string $assets = null;

    /**
     * @DTA\Data(field="assetIndex", nullable=true)
     * @DTA\Strategy(name="Object", options={"type":\App\DTO\AssetIndex::class})
     * @DTA\Validator(name="TypeCompliant", options={"type":\App\DTO\AssetIndex::class})
     */
    public ?\App\DTO\AssetIndex $asset_index = null;

    /**
     * @DTA\Data(field="mainClass", nullable=true)
     * @DTA\Validator(name="Scalar", options={"type":"string"})
     */
    public ?string $main_class = null;

    /**
     * Legacy launcher argument template used by older version JSON files.
     * @DTA\Data(field="minecraftArguments", nullable=true)
     * @DTA\Validator(name="Scalar", options={"type":"string"})
     */
    public ?string $minecraft_arguments = null;

    /**
     * @DTA\Data(field="minimumLauncherVersion", nullable=true)
     * @DTA\Validator(name="Scalar", options={"type":"int"})
     */
    public ?int $minimum_launcher_version = null;

    /**
     * @DTA\Data(field="libraries", nullable=true)
     * @DTA\Strategy(name="Object", options={"type":\App\DTO\Collection1::class})
     * @DTA\Validator(name="TypeCompliant", options={"type":\App\DTO\Collection1::class})
     */
    public ?array $libraries = null;

}
