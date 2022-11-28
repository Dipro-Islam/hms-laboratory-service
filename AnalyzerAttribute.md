# Analyzer Attribute  Setup Api Documentation

POST/PUT\
`/analyzer-attribute`

response body

######   

```
AnalyzerAttributeDto {
searchTerm	string
page	integer($int32)
size	integer($int32)
offset	integer($int32)
id	string
analyzerDto	AnalyzerDto{...}
analyzerAttributeCode	string
analyzerAttributeName	string
resultUnit	string
normalRange	string
}
```

DELETE\
`/analyzer-attribute`\
request param `id`

GET\
`/analyzer-attribute`\
request param `id`

response body

```
ApiResponseAnalyzerAttributeDto{
data	AnalyzerAttributeDto{
searchTerm	string
page	integer($int32)
size	integer($int32)
offset	integer($int32)
id	string
analyzerDto	AnalyzerDto{...}
analyzerAttributeCode	string
analyzerAttributeName	string
resultUnit	string
normalRange	string
}
apiResponseCode	string
httpStatusCode	integer($int32)
status	boolean
message	string
}
```

GET (ALL)\
`/analyzer-attribute/all`

response body

```
ApiResponseListAnalyzerDto{
data	[AnalyzerDto{
searchTerm	string
page	integer($int32)
size	integer($int32)
offset	integer($int32)
id	string
analyzerUid	string
analyzerName	string
lisInterface	integer($int32)
analyzerAttributeList	[...]
}]
apiResponseCode	string
httpStatusCode	integer($int32)
status	boolean
message	string
}
```

SEARCH\
method post\
`/analyzer-attribute/search`

Request Body

```
ApiResponseListAnalyzerAttributeDto {
data	[AnalyzerAttributeDto{
searchTerm	string
page	integer($int32)
size	integer($int32)
offset	integer($int32)
id	string
analyzerDto	AnalyzerDto{...}
analyzerAttributeCode	string
analyzerAttributeName	string
resultUnit	string
normalRange	string
}]
apiResponseCode	string
httpStatusCode	integer($int32)
status	boolean
message	string
}
```
