<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="html" indent="yes"/>
    <xsl:template match="/telecast">
        <html>
            <head>
                <title>Telecast Details</title>
                <style>body { font-family: Arial; } p { margin: 5px; }</style>
            </head>
            <body>
                <h1>Telecast: <xsl:value-of select="title"/></h1>
                <p><strong>ID:</strong> <xsl:value-of select="id"/></p>
                <p><strong>Year:</strong> <xsl:value-of select="year"/></p>
                <p>
                    <strong>Master:</strong>
                    <a href="/api/masters/{master/id}">
                        <xsl:value-of select="master/name"/>
                    </a> (Birth Year: <xsl:value-of select="master/birthYear"/>)
                </p>
                <nav>
                    <a href="/api/telecasts">All Telecasts</a> |
                    <a href="/api/masters">All Masters</a>
                </nav>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>