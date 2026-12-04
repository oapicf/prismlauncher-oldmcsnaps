<?php
declare(strict_types=1);

namespace App;

use Articus\DataTransfer as DT;
use OpenAPIGenerator\APIClient as OAGAC;
use Psr\Http\Client\ClientExceptionInterface;
use Psr\Http\Message\ResponseInterface;

/**
 * PrismLauncher Old Minecraft Snapshots
 * SDK-friendly OpenAPI description for PrismLauncher's old Minecraft snapshots metadata and the corresponding archived Minecraft version JSON documents hosted by Internet Archive.
 * The version of the OpenAPI document: 0.1.0
 */
class ApiClient extends OAGAC\AbstractApiClient
{
    //region getArchivedMinecraftVersionInfo
    /**
     * Get archived Minecraft version info
     * @param \App\DTO\GetArchivedMinecraftVersionInfoParameterData $parameters
     * @param string $responseMediaType
     * @return ResponseInterface
     * @throws ClientExceptionInterface
     * @throws DT\Exception\InvalidData
     */
    public function getArchivedMinecraftVersionInfoRaw(
        \App\DTO\GetArchivedMinecraftVersionInfoParameterData $parameters,
        string $responseMediaType = 'application/json'
    ): ResponseInterface
    {
        $request = $this->createRequest('GET', '/download/Minecraft-JSONs/{versionJsonId}.json', $this->getPathParameters($parameters), []);
        $request = $this->addAcceptHeader($request, $responseMediaType);
        return $this->httpClient->sendRequest($request);
    }

    /**
     * Get archived Minecraft version info
     * @param \App\DTO\GetArchivedMinecraftVersionInfoParameterData $parameters
     * @param string $responseMediaType
     * @return array
     * @throws ClientExceptionInterface
     * @throws DT\Exception\InvalidData
     * @throws OAGAC\Exception\InvalidResponseBodySchema
     */
    public function getArchivedMinecraftVersionInfo(
        \App\DTO\GetArchivedMinecraftVersionInfoParameterData $parameters,
        string $responseMediaType = 'application/json'
    ): array
    {
        $response = $this->getArchivedMinecraftVersionInfoRaw($parameters, $responseMediaType);
        $responseContent = null;
        $contentStrategy = null;
        $contentValidator = null;
        switch ($response->getStatusCode())
        {
            case 200:
                /* Archived Minecraft version metadata */
                $responseContent = new \App\DTO\ArchivedMinecraftVersionInfo();
                break;
            case 404:
                /* Archived version JSON not found */
                break;
        }
        $this->parseBody($response, $responseContent, $contentStrategy, $contentValidator);
        return [$responseContent, $response->getHeaders(), $response->getStatusCode(), $response->getReasonPhrase()];
    }

    /**
     * Get archived Minecraft version info
     * @param \App\DTO\GetArchivedMinecraftVersionInfoParameterData $parameters
     * @param string $responseMediaType
     * @return \App\DTO\ArchivedMinecraftVersionInfo
     * @throws ClientExceptionInterface
     * @throws DT\Exception\InvalidData
     * @throws OAGAC\Exception\InvalidResponseBodySchema
     * @throws OAGAC\Exception\UnsuccessfulResponse
     */
    public function getArchivedMinecraftVersionInfoResult(
        \App\DTO\GetArchivedMinecraftVersionInfoParameterData $parameters,
        string $responseMediaType = 'application/json'
    ): \App\DTO\ArchivedMinecraftVersionInfo
    {
        return $this->getSuccessfulContent(...$this->getArchivedMinecraftVersionInfo($parameters, $responseMediaType));
    }
    //endregion

    //region getOldMinecraftSnapshots
    /**
     * Get old Minecraft snapshots manifest
     * @param string $responseMediaType
     * @return ResponseInterface
     * @throws ClientExceptionInterface
     * @throws DT\Exception\InvalidData
     */
    public function getOldMinecraftSnapshotsRaw(
        string $responseMediaType = 'application/json'
    ): ResponseInterface
    {
        $request = $this->createRequest('GET', '/PrismLauncher/meta/main/meta/common/mojang-minecraft-old-snapshots.json', [], []);
        $request = $this->addAcceptHeader($request, $responseMediaType);
        return $this->httpClient->sendRequest($request);
    }

    /**
     * Get old Minecraft snapshots manifest
     * @param string $responseMediaType
     * @return array
     * @throws ClientExceptionInterface
     * @throws DT\Exception\InvalidData
     * @throws OAGAC\Exception\InvalidResponseBodySchema
     */
    public function getOldMinecraftSnapshots(
        string $responseMediaType = 'application/json'
    ): array
    {
        $response = $this->getOldMinecraftSnapshotsRaw($responseMediaType);
        $responseContent = null;
        $contentStrategy = null;
        $contentValidator = null;
        switch ($response->getStatusCode())
        {
            case 200:
                /* Old Minecraft snapshots manifest */
                $responseContent = new \App\DTO\OldSnapshotsManifest();
                break;
        }
        $this->parseBody($response, $responseContent, $contentStrategy, $contentValidator);
        return [$responseContent, $response->getHeaders(), $response->getStatusCode(), $response->getReasonPhrase()];
    }

    /**
     * Get old Minecraft snapshots manifest
     * @param string $responseMediaType
     * @return \App\DTO\OldSnapshotsManifest
     * @throws ClientExceptionInterface
     * @throws DT\Exception\InvalidData
     * @throws OAGAC\Exception\InvalidResponseBodySchema
     * @throws OAGAC\Exception\UnsuccessfulResponse
     */
    public function getOldMinecraftSnapshotsResult(
        string $responseMediaType = 'application/json'
    ): \App\DTO\OldSnapshotsManifest
    {
        return $this->getSuccessfulContent(...$this->getOldMinecraftSnapshots($responseMediaType));
    }
    //endregion
}

